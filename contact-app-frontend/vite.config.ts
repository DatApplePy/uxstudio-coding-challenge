import { defineConfig } from 'vite';
import react from '@vitejs/plugin-react-swc';
import tailwindcss from '@tailwindcss/vite';

// https://vite.dev/config/
export default defineConfig({
	plugins: [react(), tailwindcss()],
	build: {
		outDir: '../contact_app/src/main/resources/static',
		emptyOutDir: true,
	},
	server: {
		proxy: {
			'/contacts': 'http://localhost:8080',
			'/storage': 'http://localhost:8080',
			'/images': 'http://localhost:8080',
		},
	},
});
